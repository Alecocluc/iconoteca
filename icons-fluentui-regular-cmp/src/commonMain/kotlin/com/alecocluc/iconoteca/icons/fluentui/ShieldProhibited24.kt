package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldProhibited24: ImageVector
    get() {
        if (_ShieldProhibited24 != null) {
            return _ShieldProhibited24!!
        }
        _ShieldProhibited24 = ImageVector.Builder(
            name = "ShieldProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(11f)
                curveToRelative(0f, 5f, 2.96f, 8.68f, 8.73f, 10.95f)
                curveToRelative(0.17f, 0.07f, 0.37f, 0.07f, 0.54f, 0f)
                lineToRelative(0.43f, -0.17f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, -1.67f, -1.76f)
                curveTo(6.64f, 17.96f, 4.5f, 14.97f, 4.5f, 11f)
                verticalLineTo(6.48f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 7.5f, -2.8f)
                arcToRelative(14.36f, 14.36f, 0f, false, false, 7.5f, 2.8f)
                verticalLineToRelative(4.25f)
                curveToRelative(0.54f, 0.28f, 1.04f, 0.64f, 1.48f, 1.06f)
                lineTo(21f, 11f)
                verticalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                curveToRelative(-2.66f, 0f, -5.26f, -0.94f, -7.8f, -2.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.9f, 0f)
                curveTo(9.01f, 4.05f, 6.41f, 5f, 3.75f, 5f)
                close()
                moveTo(16.5f, 22f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-3.3f, -3.25f)
                arcToRelative(4f, 4f, 0f, false, true, 5.56f, -5.56f)
                lineToRelative(-5.57f, 5.56f)
                close()
                moveToRelative(1.05f, 1.06f)
                lineToRelative(5.56f, -5.56f)
                arcToRelative(4f, 4f, 0f, false, true, -5.56f, 5.56f)
                close()
            }
        }.build()
        return _ShieldProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldProhibited24: ImageVector? = null
