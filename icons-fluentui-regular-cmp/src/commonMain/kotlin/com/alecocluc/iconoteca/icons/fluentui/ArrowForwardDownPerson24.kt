package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowForwardDownPerson24: ImageVector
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
                moveToRelative(19.69f, 9.5f)
                lineToRelative(-2.96f, -2.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -1.14f)
                lineToRelative(0.09f, 0.08f)
                lineToRelative(4.24f, 4.24f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4.24f, 4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.14f, -0.97f)
                lineToRelative(0.08f, -0.09f)
                lineTo(19.69f, 11f)
                horizontalLineTo(14f)
                arcToRelative(7.75f, 7.75f, 0f, false, true, -7.75f, -7.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6.02f, 6.25f)
                horizontalLineTo(19.7f)
                close()
                moveTo(9f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveTo(11f, 20.43f, 9.71f, 22f, 6.5f, 22f)
                reflectiveCurveTo(2f, 20.44f, 2f, 18.88f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.99f, 0.8f, -1.78f, 1.77f, -1.78f)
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
