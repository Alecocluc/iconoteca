package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GoogleCardboardLogo: ImageVector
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
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(92.69f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, -4.1f)
                lineToRelative(24f, -24f)
                arcToRelative(2f, 2f, 0f, false, true, 2.82f, 0f)
                lineToRelative(24f, 24f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, 4.1f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveToRelative(2f, 142f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(163.31f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, -0.58f)
                lineToRelative(-24f, -24f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineToRelative(-24f, 24f)
                arcToRelative(2f, 2f, 0f, false, true, -1.41f, 0.59f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(80f, 98f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 80f, 98f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 80f, 146f)
                close()
                moveToRelative(96f, -48f)
                arcToRelative(30f, 30f, 0f, true, false, 30f, 30f)
                arcTo(30f, 30f, 0f, false, false, 176f, 98f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 176f, 146f)
                close()
            }
        }.build()
        return _GoogleCardboardLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleCardboardLogo: ImageVector? = null
