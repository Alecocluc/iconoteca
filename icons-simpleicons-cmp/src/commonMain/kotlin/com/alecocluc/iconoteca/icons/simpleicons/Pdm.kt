package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pdm: ImageVector
    get() {
        if (_Pdm != null) {
            return _Pdm!!
        }
        _Pdm = ImageVector.Builder(
            name = "Pdm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.44f, 0.418f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 3.12f, 0f)
                lineToRelative(7.69f, 4.44f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 1.56f, 2.702f)
                verticalLineToRelative(8.88f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -1.56f, 2.702f)
                lineToRelative(-7.69f, 4.44f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -3.12f, 0f)
                lineToRelative(-7.69f, -4.44f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, -1.56f, -2.702f)
                verticalLineTo(7.56f)
                arcToRelative(3.12f, 3.12f, 0f, false, true, 1.56f, -2.702f)
                close()
                moveToRelative(3.87f, 3.315f)
                lineTo(12.311f, 2.58f)
                arcToRelative(0.624f, 0.624f, 0f, false, false, -0.624f, 0f)
                lineToRelative(-7.69f, 4.44f)
                arcToRelative(0.624f, 0.624f, 0f, false, false, -0.312f, 0.54f)
                verticalLineToRelative(3.774f)
                lineToRelative(10.623f, -6.133f)
                close()
                moveToRelative(2.496f, 13.643f)
                lineToRelative(1.255f, 0.725f)
                lineToRelative(1.941f, -1.12f)
                arcToRelative(0.624f, 0.624f, 0f, false, false, 0.312f, -0.541f)
                verticalLineTo(7.56f)
                arcToRelative(0.624f, 0.624f, 0f, false, false, -0.312f, -0.54f)
                lineToRelative(-3.196f, -1.845f)
                close()
                moveToRelative(-2.497f, -1.441f)
                verticalLineTo(8.083f)
                lineToRelative(-6.8f, 3.926f)
                close()
                moveTo(3.686f, 14.217f)
                verticalLineToRelative(2.223f)
                curveToRelative(0f, 0.223f, 0.119f, 0.429f, 0.312f, 0.54f)
                lineToRelative(7.69f, 4.44f)
                arcToRelative(0.624f, 0.624f, 0f, false, false, 0.624f, 0f)
                lineToRelative(3.252f, -1.878f)
                lineToRelative(-10.55f, -6.091f)
                close()
            }
        }.build()
        return _Pdm!!
    }

@Suppress("ObjectPropertyName")
private var _Pdm: ImageVector? = null
