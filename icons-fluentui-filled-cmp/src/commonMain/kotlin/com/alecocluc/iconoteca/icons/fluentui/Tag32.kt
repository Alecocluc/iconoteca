package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tag32: ImageVector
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
                moveTo(15.64f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(7.81f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(7.82f)
                curveToRelative(0f, 0.86f, -0.34f, 1.69f, -0.95f, 2.3f)
                lineTo(16.37f, 28.05f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineToRelative(-7.81f, -7.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(15.64f, 3.95f)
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
