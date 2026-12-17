package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Engine: ImageVector
    get() {
        if (_Engine != null) {
            return _Engine!!
        }
        _Engine = ImageVector.Builder(
            name = "Engine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 112f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(224f)
                verticalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(195.31f)
                lineTo(160f, 219.31f)
                arcTo(15.86f, 15.86f, 0f, false, true, 148.69f, 224f)
                horizontalLineTo(83.31f)
                arcTo(15.86f, 15.86f, 0f, false, true, 72f, 219.31f)
                lineTo(36.69f, 184f)
                arcTo(15.86f, 15.86f, 0f, false, true, 32f, 172.69f)
                verticalLineTo(152f)
                horizontalLineTo(16f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(32f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 48f, 64f)
                horizontalLineToRelative(64f)
                verticalLineTo(48f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(128f)
                verticalLineTo(64f)
                horizontalLineToRelative(20.69f)
                arcTo(15.86f, 15.86f, 0f, false, true, 160f, 68.69f)
                lineTo(195.31f, 104f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Engine!!
    }

@Suppress("ObjectPropertyName")
private var _Engine: ImageVector? = null
