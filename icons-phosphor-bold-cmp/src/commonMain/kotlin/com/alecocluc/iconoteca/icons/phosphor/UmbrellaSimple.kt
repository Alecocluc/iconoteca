package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UmbrellaSimple: ImageVector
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
                moveTo(243.93f, 126.3f)
                arcTo(116.43f, 116.43f, 0f, false, false, 49f, 50.81f)
                arcToRelative(115.45f, 115.45f, 0f, false, false, -37f, 75.49f)
                arcTo(20f, 20f, 0f, false, false, 32f, 148f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(52f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(84f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -21.7f)
                close()
                moveTo(36.44f, 124f)
                arcTo(92.45f, 92.45f, 0f, false, true, 190.69f, 68.46f)
                arcTo(91.56f, 91.56f, 0f, false, true, 219.56f, 124f)
                close()
            }
        }.build()
        return _UmbrellaSimple!!
    }

@Suppress("ObjectPropertyName")
private var _UmbrellaSimple: ImageVector? = null
