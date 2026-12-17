package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareNine: ImageVector
    get() {
        if (_NumberSquareNine != null) {
            return _NumberSquareNine!!
        }
        _NumberSquareNine = ImageVector.Builder(
            name = "NumberSquareNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(145f, 78.55f)
                arcTo(34f, 34f, 0f, true, false, 127.94f, 142f)
                arcToRelative(33.56f, 33.56f, 0f, false, false, 5.67f, -0.49f)
                lineToRelative(-18.76f, 31.42f)
                arcToRelative(6f, 6f, 0f, false, false, 10.3f, 6.16f)
                lineTo(157.45f, 125f)
                arcTo(34f, 34f, 0f, false, false, 145f, 78.55f)
                close()
                moveTo(147.06f, 119f)
                verticalLineToRelative(0f)
                arcTo(22f, 22f, 0f, true, true, 139f, 89f)
                arcTo(22f, 22f, 0f, false, true, 147.05f, 119f)
                close()
            }
        }.build()
        return _NumberSquareNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareNine: ImageVector? = null
