package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Password: ImageVector
    get() {
        if (_Password != null) {
            return _Password!!
        }
        _Password = ImageVector.Builder(
            name = "Password",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(248f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                horizontalLineTo(240f)
                arcTo(8f, 8f, 0f, false, true, 248f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(84f, 54.5f)
                lineTo(112f, 117f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(21f)
                lineTo(76f, 110.5f)
                arcToRelative(8f, 8f, 0f, false, false, -5f, 15.22f)
                lineToRelative(20f, 6.49f)
                lineToRelative(-12.34f, 17f)
                arcToRelative(8f, 8f, 0f, true, false, 12.94f, 9.4f)
                lineToRelative(12.34f, -17f)
                lineToRelative(12.34f, 17f)
                arcToRelative(8f, 8f, 0f, true, false, 12.94f, -9.4f)
                lineToRelative(-12.34f, -17f)
                lineToRelative(20f, -6.49f)
                arcTo(8f, 8f, 0f, false, false, 132f, 110.5f)
                close()
                moveTo(238f, 115.64f)
                arcTo(8f, 8f, 0f, false, false, 228f, 110.5f)
                lineTo(208f, 117f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(21f)
                lineToRelative(-20f, -6.49f)
                arcToRelative(8f, 8f, 0f, false, false, -4.95f, 15.22f)
                lineToRelative(20f, 6.49f)
                lineToRelative(-12.34f, 17f)
                arcToRelative(8f, 8f, 0f, true, false, 12.94f, 9.4f)
                lineToRelative(12.34f, -17f)
                lineToRelative(12.34f, 17f)
                arcToRelative(8f, 8f, 0f, true, false, 12.94f, -9.4f)
                lineToRelative(-12.34f, -17f)
                lineToRelative(20f, -6.49f)
                arcTo(8f, 8f, 0f, false, false, 238f, 115.64f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
