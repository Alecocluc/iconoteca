package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Fulcrum: ImageVector
    get() {
        if (_Fulcrum != null) {
            return _Fulcrum!!
        }
        _Fulcrum = ImageVector.Builder(
            name = "Fulcrum",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(63.8f, 164.1f)
                lineTo(28.4f, 207.7f)
                lineTo(-7f, 164.1f)
                lineTo(28.4f, 120.6f)
                lineTo(63.8f, 164.1f)
                close()
                moveTo(112.2f, 0f)
                lineToRelative(-20.5f, 198.2f)
                lineToRelative(-51f, 57.8f)
                lineToRelative(51f, 57.8f)
                lineToRelative(20.5f, 198.2f)
                lineToRelative(0f, -211.1f)
                lineToRelative(-41.1f, -44.9f)
                lineToRelative(41.1f, -44.9f)
                lineToRelative(0f, -211.1f)
                close()
                moveToRelative(79.7f, 164.1f)
                lineToRelative(35.4f, 43.6f)
                lineToRelative(35.4f, -43.6f)
                lineToRelative(-35.4f, -43.5f)
                lineToRelative(-35.4f, 43.5f)
                close()
                moveToRelative(-48.5f, 47f)
                lineToRelative(41.1f, 44.9f)
                lineToRelative(-41.1f, 44.9f)
                lineToRelative(0f, 211.1f)
                lineToRelative(20.6f, -198.2f)
                lineToRelative(51f, -57.8f)
                lineToRelative(-51f, -57.8f)
                lineToRelative(-20.6f, -198.2f)
                lineToRelative(0f, 211.1f)
                close()
            }
        }.build()
        return _Fulcrum!!
    }

@Suppress("ObjectPropertyName")
private var _Fulcrum: ImageVector? = null
