package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Password: ImageVector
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
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 216f, 48f)
                close()
                moveTo(64f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(73.3f, -39.81f)
                lineToRelative(-12.36f, 4f)
                lineToRelative(7.64f, 10.5f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, 9.41f)
                lineTo(112f, 141.61f)
                lineToRelative(-7.63f, 10.51f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.41f)
                lineToRelative(7.64f, -10.5f)
                lineToRelative(-12.36f, -4f)
                arcToRelative(8f, 8f, 0f, true, true, 5f, -15.21f)
                lineTo(104f, 117f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(13f)
                lineToRelative(12.35f, -4f)
                arcToRelative(8f, 8f, 0f, true, true, 5f, 15.21f)
                close()
                moveToRelative(72f, 0f)
                lineToRelative(-12.36f, 4f)
                lineToRelative(7.64f, 10.5f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, 9.41f)
                lineTo(184f, 141.61f)
                lineToRelative(-7.63f, 10.51f)
                arcToRelative(8f, 8f, 0f, true, true, -13f, -9.41f)
                lineToRelative(7.64f, -10.5f)
                lineToRelative(-12.36f, -4f)
                arcToRelative(8f, 8f, 0f, true, true, 5f, -15.21f)
                lineTo(176f, 117f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(13f)
                lineToRelative(12.35f, -4f)
                arcToRelative(8f, 8f, 0f, false, true, 5f, 15.21f)
                close()
            }
        }.build()
        return _Password!!
    }

@Suppress("ObjectPropertyName")
private var _Password: ImageVector? = null
