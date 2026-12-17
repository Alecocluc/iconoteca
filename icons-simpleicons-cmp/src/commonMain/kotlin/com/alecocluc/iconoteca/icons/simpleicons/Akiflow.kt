package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Akiflow: ImageVector
    get() {
        if (_Akiflow != null) {
            return _Akiflow!!
        }
        _Akiflow = ImageVector.Builder(
            name = "Akiflow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.425f, 5.2f)
                lineTo(5.457f, 18f)
                horizontalLineToRelative(5.795f)
                lineToRelative(0.948f, -2.99f)
                lineToRelative(0.947f, 2.99f)
                horizontalLineToRelative(5.795f)
                lineTo(14.974f, 5.2f)
                close()
                moveToRelative(0.836f, 0.8f)
                horizontalLineToRelative(4.124f)
                lineToRelative(3.472f, 11.2f)
                horizontalLineToRelative(-4.124f)
                lineToRelative(-1.152f, -3.632f)
                close()
                moveToRelative(-0.543f, 0.957f)
                lineToRelative(2.063f, 6.728f)
                lineToRelative(-1.113f, 3.515f)
                horizontalLineTo(6.543f)
                close()
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 0.8f)
                curveTo(18.186f, 0.8f, 23.2f, 5.813f, 23.2f, 12f)
                curveToRelative(0f, 6.186f, -5.014f, 11.2f, -11.2f, 11.2f)
                curveTo(5.814f, 23.2f, 0.8f, 18.186f, 0.8f, 12f)
                curveTo(0.8f, 5.814f, 5.814f, 0.8f, 12f, 0.8f)
                close()
            }
        }.build()
        return _Akiflow!!
    }

@Suppress("ObjectPropertyName")
private var _Akiflow: ImageVector? = null
