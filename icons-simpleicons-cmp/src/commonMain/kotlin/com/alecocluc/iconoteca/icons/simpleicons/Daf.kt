package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Daf: ImageVector
    get() {
        if (_Daf != null) {
            return _Daf!!
        }
        _Daf = ImageVector.Builder(
            name = "Daf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.649f, 12.782f)
                horizontalLineToRelative(-2.643f)
                verticalLineTo(8.723f)
                horizontalLineTo(24f)
                verticalLineToRelative(1.183f)
                horizontalLineToRelative(-4.351f)
                verticalLineToRelative(0.723f)
                horizontalLineToRelative(4.277f)
                verticalLineToRelative(1.147f)
                horizontalLineToRelative(-4.277f)
                close()
                moveToRelative(-7.51f, -3.039f)
                lineToRelative(-1.831f, 3.05f)
                horizontalLineTo(7.76f)
                lineToRelative(2.414f, -4.07f)
                horizontalLineToRelative(3.924f)
                lineToRelative(2.424f, 4.07f)
                horizontalLineToRelative(-5.364f)
                lineToRelative(0.64f, -1.06f)
                horizontalLineToRelative(1.534f)
                close()
                moveTo(0.004f, 12.785f)
                verticalLineTo(8.741f)
                horizontalLineToRelative(4.99f)
                curveToRelative(1.62f, 0f, 2.773f, 0.738f, 2.773f, 1.994f)
                curveToRelative(0f, 1.196f, -0.914f, 2.05f, -2.82f, 2.05f)
                close()
                moveToRelative(4.008f, -1.034f)
                curveToRelative(0.621f, 0f, 0.985f, -0.53f, 0.985f, -0.935f)
                curveToRelative(0f, -0.413f, -0.325f, -0.896f, -0.967f, -0.896f)
                horizontalLineTo(2.671f)
                verticalLineToRelative(1.831f)
                close()
                moveTo(0f, 13.731f)
                horizontalLineToRelative(23.926f)
                verticalLineToRelative(1.546f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Daf!!
    }

@Suppress("ObjectPropertyName")
private var _Daf: ImageVector? = null
