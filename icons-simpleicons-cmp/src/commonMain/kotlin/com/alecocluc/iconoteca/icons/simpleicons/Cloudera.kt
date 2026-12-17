package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cloudera: ImageVector
    get() {
        if (_Cloudera != null) {
            return _Cloudera!!
        }
        _Cloudera = ImageVector.Builder(
            name = "Cloudera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(0.344f, 20.251f)
                arcToRelative(8.25f, 8.25f, 0f, true, true, 0f, -16.502f)
                arcToRelative(8.21f, 8.21f, 0f, false, true, 5.633f, 2.234f)
                lineTo(15.519f, 8.53f)
                arcToRelative(4.686f, 4.686f, 0f, false, false, -3.175f, -1.239f)
                arcToRelative(4.709f, 4.709f, 0f, true, false, 3.284f, 8.081f)
                lineToRelative(2.657f, 2.346f)
                arcToRelative(8.224f, 8.224f, 0f, false, true, -5.941f, 2.533f)
                close()
            }
        }.build()
        return _Cloudera!!
    }

@Suppress("ObjectPropertyName")
private var _Cloudera: ImageVector? = null
