package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonDress: ImageVector
    get() {
        if (_PersonDress != null) {
            return _PersonDress!!
        }
        _PersonDress = ImageVector.Builder(
            name = "PersonDress",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 24f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveTo(112f, 384f)
                lineToRelative(-25.8f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, -10.7f, -15.2f, -21.1f)
                lineToRelative(43f, -129f)
                lineToRelative(-48.3f, 65.1f)
                curveToRelative(-10.5f, 14.2f, -30.6f, 17.2f, -44.8f, 6.6f)
                reflectiveCurveToRelative(-17.2f, -30.6f, -6.6f, -44.8f)
                lineToRelative(70.5f, -95f)
                curveTo(110f, 132f, 149.7f, 112f, 192f, 112f)
                reflectiveCurveToRelative(82f, 20f, 107.2f, 53.9f)
                lineToRelative(70.5f, 95f)
                curveToRelative(10.5f, 14.2f, 7.6f, 34.2f, -6.6f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.6f, -44.8f, -6.6f)
                lineTo(270f, 234f)
                lineTo(313f, 362.9f)
                curveToRelative(3.5f, 10.4f, -4.3f, 21.1f, -15.2f, 21.1f)
                lineToRelative(-25.8f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -128f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -128f)
                close()
            }
        }.build()
        return _PersonDress!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDress: ImageVector? = null
