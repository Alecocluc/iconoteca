package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UsersFour: ImageVector
    get() {
        if (_UsersFour != null) {
            return _UsersFour!!
        }
        _UsersFour = ImageVector.Builder(
            name = "UsersFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.4f, 124.8f)
                arcToRelative(6f, 6f, 0f, false, false, 8.4f, -1.2f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.4f, 1.19f)
                arcToRelative(5.59f, 5.59f, 0f, false, false, 1.19f, -1.19f)
                horizontalLineToRelative(0f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.21f)
                arcToRelative(65.74f, 65.74f, 0f, false, false, -29.69f, -22.26f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.32f, 65.32f, 0f, false, false, 128f, 110.7f)
                arcToRelative(65.32f, 65.32f, 0f, false, false, -24.89f, -16.57f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.69f, 65.69f, 0f, false, false, 27.2f, 116.4f)
                arcTo(6f, 6f, 0f, false, false, 28.4f, 124.8f)
                close()
                moveTo(176f, 38f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 38f)
                close()
                moveTo(80f, 38f)
                arcTo(26f, 26f, 0f, true, true, 54f, 64f)
                arcTo(26f, 26f, 0f, false, true, 80f, 38f)
                close()
                moveTo(199.11f, 198.13f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.32f, 65.32f, 0f, false, false, 128f, 214.7f)
                arcToRelative(65.32f, 65.32f, 0f, false, false, -24.89f, -16.57f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.69f, 65.69f, 0f, false, false, 27.2f, 220.4f)
                arcToRelative(6f, 6f, 0f, true, false, 9.6f, 7.2f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 8.4f, 1.19f)
                arcToRelative(5.59f, 5.59f, 0f, false, false, 1.19f, -1.19f)
                horizontalLineToRelative(0f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.21f)
                arcTo(65.74f, 65.74f, 0f, false, false, 199.11f, 198.13f)
                close()
                moveTo(80f, 142f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 80f, 142f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 142f)
                close()
            }
        }.build()
        return _UsersFour!!
    }

@Suppress("ObjectPropertyName")
private var _UsersFour: ImageVector? = null
