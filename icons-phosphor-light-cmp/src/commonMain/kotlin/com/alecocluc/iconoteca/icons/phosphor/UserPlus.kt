package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UserPlus: ImageVector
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
                moveTo(254f, 136f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(230f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(142f)
                horizontalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 254f, 136f)
                close()
                moveToRelative(-57.41f, 60.14f)
                arcToRelative(6f, 6f, 0f, true, true, -9.18f, 7.72f)
                curveTo(166.9f, 179.45f, 138.69f, 166f, 108f, 166f)
                reflectiveCurveToRelative(-58.89f, 13.45f, -79.41f, 37.86f)
                arcToRelative(6f, 6f, 0f, false, true, -9.18f, -7.72f)
                curveTo(35.14f, 177.41f, 55f, 164.48f, 77f, 158.25f)
                arcToRelative(66f, 66f, 0f, true, true, 62f, 0f)
                curveTo(161f, 164.48f, 180.86f, 177.41f, 196.59f, 196.14f)
                close()
                moveTo(108f, 154f)
                arcToRelative(54f, 54f, 0f, true, false, -54f, -54f)
                arcTo(54.06f, 54.06f, 0f, false, false, 108f, 154f)
                close()
            }
        }.build()
        return _UserPlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserPlus: ImageVector? = null
