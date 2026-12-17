package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GoogleCardboardLogo: ImageVector
    get() {
        if (_GoogleCardboardLogo != null) {
            return _GoogleCardboardLogo!!
        }
        _GoogleCardboardLogo = ImageVector.Builder(
            name = "GoogleCardboardLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(92.69f)
                arcToRelative(8f, 8f, 0f, false, false, 5.65f, -2.34f)
                lineToRelative(24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.65f, 2.34f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 224f, 56f)
                close()
                moveTo(80f, 152f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 80f, 152f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(92.69f)
                arcTo(15.86f, 15.86f, 0f, false, false, 104f, 203.31f)
                lineToRelative(24f, -24f)
                lineToRelative(24f, 24f)
                arcTo(15.89f, 15.89f, 0f, false, false, 163.31f, 208f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(163.31f)
                lineToRelative(-24f, -24f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineToRelative(-24f, 24f)
                horizontalLineTo(32f)
                verticalLineTo(64f)
                horizontalLineTo(224f)
                close()
                moveTo(80f, 160f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 80f, 160f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 112f)
                close()
                moveToRelative(96f, 48f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 176f, 160f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 112f)
                close()
            }
        }.build()
        return _GoogleCardboardLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleCardboardLogo: ImageVector? = null
