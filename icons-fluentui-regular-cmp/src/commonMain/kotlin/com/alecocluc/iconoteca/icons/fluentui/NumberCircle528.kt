package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle528: ImageVector
    get() {
        if (_NumberCircle528 != null) {
            return _NumberCircle528!!
        }
        _NumberCircle528 = ImageVector.Builder(
            name = "NumberCircle528",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12f)
                curveToRelative(-0.4f, 0f, -0.73f, 0.31f, -0.75f, 0.7f)
                lineTo(11f, 13.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.75f, 0.8f)
                horizontalLineToRelative(0.32f)
                arcToRelative(153.43f, 153.43f, 0f, false, true, 2.09f, 0.03f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, -2.77f, 4.13f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.29f, 0.77f)
                arcToRelative(4.24f, 4.24f, 0f, true, false, 4.2f, -6.4f)
                lineToRelative(-1.48f, -0.03f)
                horizontalLineToRelative(-0.28f)
                lineToRelative(0.17f, -3f)
                horizontalLineToRelative(3.8f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
            }
        }.build()
        return _NumberCircle528!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle528: ImageVector? = null
