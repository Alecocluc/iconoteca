package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CubeTransparent: ImageVector
    get() {
        if (_CubeTransparent != null) {
            return _CubeTransparent!!
        }
        _CubeTransparent = ImageVector.Builder(
            name = "CubeTransparent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 96f)
                verticalLineTo(216f)
                horizontalLineTo(96f)
                lineTo(40f, 160f)
                verticalLineTo(40f)
                horizontalLineTo(160f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.66f, 90.34f)
                horizontalLineToRelative(0f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 160f, 32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 2.3f, 5.61f)
                lineToRelative(56f, 56f)
                horizontalLineToRelative(0f)
                arcTo(8f, 8f, 0f, false, false, 96f, 224f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, false, 221.66f, 90.34f)
                close()
                moveTo(168f, 59.31f)
                lineTo(196.69f, 88f)
                horizontalLineTo(168f)
                close()
                moveTo(88f, 196.69f)
                lineTo(59.31f, 168f)
                horizontalLineTo(88f)
                close()
                moveTo(88f, 152f)
                horizontalLineTo(48f)
                verticalLineTo(59.31f)
                lineToRelative(40f, 40f)
                close()
                moveTo(59.31f, 48f)
                horizontalLineTo(152f)
                verticalLineTo(88f)
                horizontalLineTo(99.31f)
                close()
                moveTo(152f, 104f)
                verticalLineToRelative(48f)
                horizontalLineTo(104f)
                verticalLineTo(104f)
                close()
                moveTo(104f, 208f)
                verticalLineTo(168f)
                horizontalLineToRelative(52.69f)
                lineToRelative(40f, 40f)
                close()
                moveToRelative(104f, -11.31f)
                lineToRelative(-40f, -40f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _CubeTransparent!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTransparent: ImageVector? = null
