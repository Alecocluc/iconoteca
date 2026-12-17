package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.UmbrellaSimple: ImageVector
    get() {
        if (_UmbrellaSimple != null) {
            return _UmbrellaSimple!!
        }
        _UmbrellaSimple = ImageVector.Builder(
            name = "UmbrellaSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238f, 126.79f)
                arcTo(110.43f, 110.43f, 0f, false, false, 53.11f, 55.22f)
                arcToRelative(109.51f, 109.51f, 0f, false, false, -35.06f, 71.57f)
                arcTo(14f, 14f, 0f, false, false, 32f, 142f)
                horizontalLineToRelative(90f)
                verticalLineToRelative(58f)
                arcToRelative(30f, 30f, 0f, false, false, 60f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                arcToRelative(18f, 18f, 0f, false, true, -36f, 0f)
                verticalLineTo(142f)
                horizontalLineToRelative(90f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -15.21f)
                close()
                moveToRelative(-12.49f, 2.56f)
                arcTo(2f, 2f, 0f, false, true, 224f, 130f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -1.49f, -0.65f)
                arcToRelative(2f, 2f, 0f, false, true, -0.53f, -1.56f)
                arcTo(98.43f, 98.43f, 0f, false, true, 194.76f, 64.05f)
                arcTo(97.5f, 97.5f, 0f, false, true, 226f, 127.79f)
                arcTo(2f, 2f, 0f, false, true, 225.46f, 129.35f)
                close()
            }
        }.build()
        return _UmbrellaSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UmbrellaSimple: ImageVector? = null
