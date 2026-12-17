package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SportSoccer20: ImageVector
    get() {
        if (_SportSoccer20 != null) {
            return _SportSoccer20!!
        }
        _SportSoccer20 = ImageVector.Builder(
            name = "SportSoccer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(7.1f, 3.63f)
                lineToRelative(2.4f, 1.4f)
                verticalLineToRelative(1.7f)
                lineTo(6.73f, 8.7f)
                lineToRelative(-1.56f, -0.57f)
                lineToRelative(-0.62f, -2.51f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, 2.54f, -1.98f)
                close()
                moveTo(3.02f, 10.7f)
                lineToRelative(1.83f, -1.62f)
                lineToRelative(1.55f, 0.56f)
                lineToRelative(1.04f, 3.3f)
                lineTo(6.73f, 14f)
                horizontalLineTo(4.25f)
                arcToRelative(6.96f, 6.96f, 0f, false, true, -1.22f, -3.3f)
                close()
                moveToRelative(5.34f, 6.12f)
                lineToRelative(-0.81f, -2.25f)
                lineToRelative(0.7f, -1.06f)
                horizontalLineToRelative(3.47f)
                lineToRelative(0.72f, 1.06f)
                lineToRelative(-0.82f, 2.25f)
                arcToRelative(7.02f, 7.02f, 0f, false, true, -3.26f, 0f)
                close()
                moveTo(15.75f, 14f)
                horizontalLineToRelative(-2.48f)
                lineToRelative(-0.72f, -1.08f)
                lineToRelative(1.02f, -3.29f)
                lineToRelative(1.57f, -0.56f)
                lineToRelative(1.83f, 1.62f)
                arcToRelative(6.96f, 6.96f, 0f, false, true, -1.22f, 3.3f)
                close()
                moveToRelative(-0.3f, -8.38f)
                lineToRelative(-0.62f, 2.5f)
                lineToRelative(-1.58f, 0.57f)
                lineToRelative(-2.75f, -1.95f)
                verticalLineToRelative(-1.7f)
                lineToRelative(2.4f, -1.4f)
                curveToRelative(1f, 0.45f, 1.88f, 1.13f, 2.56f, 1.98f)
                close()
            }
        }.build()
        return _SportSoccer20!!
    }

@Suppress("ObjectPropertyName")
private var _SportSoccer20: ImageVector? = null
