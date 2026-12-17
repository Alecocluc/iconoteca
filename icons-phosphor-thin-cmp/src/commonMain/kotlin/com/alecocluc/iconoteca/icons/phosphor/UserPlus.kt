package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UserPlus: ImageVector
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
            ) {
                moveTo(252f, 136f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(228f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(140f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 252f, 136f)
                close()
                moveToRelative(-56.94f, 61.43f)
                arcToRelative(4f, 4f, 0f, false, true, -6.12f, 5.14f)
                curveTo(168f, 177.7f, 139.3f, 164f, 108f, 164f)
                reflectiveCurveToRelative(-60f, 13.7f, -80.94f, 38.57f)
                arcToRelative(4f, 4f, 0f, true, true, -6.12f, -5.14f)
                curveToRelative(16.71f, -19.9f, 38.13f, -33.13f, 61.89f, -38.59f)
                arcToRelative(64f, 64f, 0f, true, true, 50.34f, 0f)
                curveTo(156.93f, 164.3f, 178.35f, 177.53f, 195.06f, 197.43f)
                close()
                moveTo(108f, 156f)
                arcToRelative(56f, 56f, 0f, true, false, -56f, -56f)
                arcTo(56.06f, 56.06f, 0f, false, false, 108f, 156f)
                close()
            }
        }.build()
        return _UserPlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserPlus: ImageVector? = null
