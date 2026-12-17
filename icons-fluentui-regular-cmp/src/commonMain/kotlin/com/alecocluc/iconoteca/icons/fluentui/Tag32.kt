package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag32: ImageVector
    get() {
        if (_Tag32 != null) {
            return _Tag32!!
        }
        _Tag32 = ImageVector.Builder(
            name = "Tag32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.93f, 3f)
                curveToRelative(-0.86f, 0f, -1.68f, 0.34f, -2.3f, 0.95f)
                lineTo(3.97f, 15.63f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(7.81f, 7.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineToRelative(11.68f, -11.68f)
                curveToRelative(0.61f, -0.61f, 0.95f, -1.44f, 0.95f, -2.3f)
                verticalLineTo(6.25f)
                curveTo(29f, 4.45f, 27.55f, 3f, 25.75f, 3f)
                horizontalLineToRelative(-7.82f)
                close()
                moveToRelative(-0.88f, 2.37f)
                curveToRelative(0.23f, -0.24f, 0.55f, -0.37f, 0.88f, -0.37f)
                horizontalLineToRelative(7.82f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7.82f)
                curveToRelative(0f, 0.33f, -0.13f, 0.65f, -0.36f, 0.88f)
                lineTo(14.96f, 26.63f)
                curveToRelative(-0.5f, 0.49f, -1.28f, 0.49f, -1.77f, 0f)
                lineToRelative(-7.82f, -7.82f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineTo(17.05f, 5.37f)
                close()
                moveTo(23f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
            }
        }.build()
        return _Tag32!!
    }

@Suppress("ObjectPropertyName")
private var _Tag32: ImageVector? = null
