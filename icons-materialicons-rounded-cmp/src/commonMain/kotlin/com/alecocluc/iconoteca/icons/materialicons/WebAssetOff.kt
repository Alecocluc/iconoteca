package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.WebAssetOff: ImageVector
    get() {
        if (_WebAssetOff != null) {
            return _WebAssetOff!!
        }
        _WebAssetOff = ImageVector.Builder(
            name = "WebAssetOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.83f, 4f)
                horizontalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.34f, -0.09f, 0.66f, -0.23f, 0.94f)
                lineTo(20f, 17.17f)
                verticalLineTo(8f)
                horizontalLineToRelative(-9.17f)
                lineToRelative(-4f, -4f)
                close()
                moveToRelative(12.95f, 18.61f)
                lineTo(17.17f, 20f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.34f, 0.08f, -0.66f, 0.23f, -0.94f)
                lineToRelative(-0.84f, -0.84f)
                arcTo(0.996f, 0.996f, 0f, true, true, 2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                curveToRelative(-0.38f, 0.4f, -1.01f, 0.4f, -1.4f, 0.01f)
                close()
                moveTo(15.17f, 18f)
                lineToRelative(-10f, -10f)
                horizontalLineTo(4f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(11.17f)
                close()
            }
        }.build()
        return _WebAssetOff!!
    }

@Suppress("ObjectPropertyName")
private var _WebAssetOff: ImageVector? = null
