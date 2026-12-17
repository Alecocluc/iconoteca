package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Tag32: ImageVector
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
                moveTo(17.89f, 3f)
                curveToRelative(-0.86f, 0f, -1.69f, 0.34f, -2.3f, 0.95f)
                lineTo(3.95f, 15.6f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(7.86f, 7.86f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 4.6f, 0f)
                lineTo(28.05f, 16.4f)
                curveToRelative(0.6f, -0.61f, 0.95f, -1.44f, 0.95f, -2.3f)
                verticalLineTo(6.25f)
                curveTo(29f, 4.45f, 27.55f, 3f, 25.75f, 3f)
                horizontalLineTo(17.9f)
                close()
                moveToRelative(-1.6f, 1.66f)
                curveToRelative(0.43f, -0.42f, 1f, -0.66f, 1.6f, -0.66f)
                horizontalLineToRelative(7.86f)
                curveTo(27f, 4f, 28f, 5f, 28f, 6.25f)
                verticalLineToRelative(7.86f)
                curveToRelative(0f, 0.6f, -0.24f, 1.17f, -0.66f, 1.6f)
                lineTo(15.7f, 27.33f)
                curveToRelative(-0.88f, 0.88f, -2.3f, 0.88f, -3.18f, 0f)
                lineToRelative(-7.86f, -7.86f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -3.18f)
                lineTo(16.3f, 4.66f)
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
