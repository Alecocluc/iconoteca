package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserPlus: ImageVector
    get() {
        if (_UserPlus != null) {
            return _UserPlus!!
        }
        _UserPlus = ImageVector.Builder(
            name = "UserPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 100f)
                arcToRelative(60f, 60f, 0f, true, true, -60f, -60f)
                arcTo(60f, 60f, 0f, false, true, 168f, 100f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 136f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(232f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(144f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 256f, 136f)
                close()
                moveToRelative(-57.87f, 58.85f)
                arcToRelative(8f, 8f, 0f, false, true, -12.26f, 10.3f)
                curveTo(165.75f, 181.19f, 138.09f, 168f, 108f, 168f)
                reflectiveCurveToRelative(-57.75f, 13.19f, -77.87f, 37.15f)
                arcToRelative(8f, 8f, 0f, false, true, -12.25f, -10.3f)
                curveToRelative(14.94f, -17.78f, 33.52f, -30.41f, 54.17f, -37.17f)
                arcToRelative(68f, 68f, 0f, true, true, 71.9f, 0f)
                curveTo(164.6f, 164.44f, 183.18f, 177.07f, 198.13f, 194.85f)
                close()
                moveTo(108f, 152f)
                arcToRelative(52f, 52f, 0f, true, false, -52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 108f, 152f)
                close()
            }
        }.build()
        return _UserPlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserPlus: ImageVector? = null
