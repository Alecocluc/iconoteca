package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowForwardDownPerson24: ImageVector
    get() {
        if (_ArrowForwardDownPerson24 != null) {
            return _ArrowForwardDownPerson24!!
        }
        _ArrowForwardDownPerson24 = ImageVector.Builder(
            name = "ArrowForwardDownPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.3f, 5.7f)
                arcToRelative(1f, 1f, 0f, true, true, 1.41f, -1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.41f, -1.4f)
                lineToRelative(3.29f, -3.3f)
                horizontalLineTo(13f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -7.75f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 5.78f, 6f)
                horizontalLineToRelative(6.81f)
                lineToRelative(-3.3f, -3.3f)
                close()
                moveTo(9f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveTo(11f, 20.43f, 9.71f, 22f, 6.5f, 22f)
                reflectiveCurveTo(2f, 20.44f, 2f, 18.87f)
                verticalLineToRelative(-0.1f)
                curveTo(2f, 17.8f, 2.8f, 17f, 3.77f, 17f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _ArrowForwardDownPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowForwardDownPerson24: ImageVector? = null
