package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownExclamation24: ImageVector
    get() {
        if (_ArrowDownExclamation24 != null) {
            return _ArrowDownExclamation24!!
        }
        _ArrowDownExclamation24 = ImageVector.Builder(
            name = "ArrowDownExclamation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.69f)
                lineToRelative(-2.22f, -2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(18f, 19.44f)
                verticalLineTo(2.75f)
                close()
                moveTo(3.12f, 5.88f)
                arcToRelative(3.88f, 3.88f, 0f, true, true, 7.76f, 0f)
                curveToRelative(0f, 2.95f, -1.2f, 6.56f, -1.82f, 8.2f)
                arcTo(2.19f, 2.19f, 0f, false, true, 7f, 15.5f)
                curveToRelative(-0.9f, 0f, -1.74f, -0.55f, -2.06f, -1.42f)
                curveToRelative(-0.6f, -1.65f, -1.82f, -5.28f, -1.82f, -8.2f)
                close()
                moveTo(7f, 3.5f)
                arcToRelative(2.38f, 2.38f, 0f, false, false, -2.38f, 2.38f)
                curveToRelative(0f, 2.62f, 1.12f, 6.03f, 1.73f, 7.68f)
                curveToRelative(0.1f, 0.26f, 0.35f, 0.44f, 0.65f, 0.44f)
                curveToRelative(0.3f, 0f, 0.56f, -0.18f, 0.66f, -0.44f)
                curveToRelative(0.6f, -1.64f, 1.72f, -5.03f, 1.72f, -7.68f)
                arcTo(2.38f, 2.38f, 0f, false, false, 7f, 3.5f)
                close()
                moveToRelative(-2.5f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(2.5f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _ArrowDownExclamation24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownExclamation24: ImageVector? = null
