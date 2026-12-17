package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberSquareTwo: ImageVector
    get() {
        if (_NumberSquareTwo != null) {
            return _NumberSquareTwo!!
        }
        _NumberSquareTwo = ImageVector.Builder(
            name = "NumberSquareTwo",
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
                moveToRelative(-52f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, -4.8f, -9.6f)
                lineToRelative(43.17f, -57.56f)
                arcTo(18f, 18f, 0f, true, false, 111f, 98f)
                arcToRelative(6f, 6f, 0f, true, true, -11.31f, -4f)
                arcTo(30f, 30f, 0f, true, true, 152f, 122.06f)
                lineTo(116f, 170f)
                horizontalLineToRelative(36f)
                arcTo(6f, 6f, 0f, false, true, 158f, 176f)
                close()
            }
        }.build()
        return _NumberSquareTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareTwo: ImageVector? = null
