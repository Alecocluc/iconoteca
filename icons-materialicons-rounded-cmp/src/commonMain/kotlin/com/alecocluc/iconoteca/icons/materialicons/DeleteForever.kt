package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DeleteForever: ImageVector
    get() {
        if (_DeleteForever != null) {
            return _DeleteForever!!
        }
        _DeleteForever = ImageVector.Builder(
            name = "DeleteForever",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(3.17f, -6.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineTo(12f, 12.59f)
                lineToRelative(1.41f, -1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, 1.41f)
                lineTo(13.41f, 14f)
                lineToRelative(1.41f, 1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(12f, 15.41f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineTo(10.59f, 14f)
                lineToRelative(-1.42f, -1.41f)
                close()
                moveTo(18f, 4f)
                horizontalLineToRelative(-2.5f)
                lineToRelative(-0.71f, -0.71f)
                curveToRelative(-0.18f, -0.18f, -0.44f, -0.29f, -0.7f, -0.29f)
                horizontalLineTo(9.91f)
                curveToRelative(-0.26f, 0f, -0.52f, 0.11f, -0.7f, 0.29f)
                lineTo(8.5f, 4f)
                horizontalLineTo(6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(12f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _DeleteForever!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteForever: ImageVector? = null
