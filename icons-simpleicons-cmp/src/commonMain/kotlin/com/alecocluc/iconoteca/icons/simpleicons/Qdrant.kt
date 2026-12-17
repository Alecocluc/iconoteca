package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qdrant: ImageVector
    get() {
        if (_Qdrant != null) {
            return _Qdrant!!
        }
        _Qdrant = ImageVector.Builder(
            name = "Qdrant",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 16.5f)
                lineToRelative(3.897f, -2.25f)
                verticalLineToRelative(-4.5f)
                lineTo(12f, 7.5f)
                lineTo(8.103f, 9.75f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(1.607f, 18f)
                lineTo(12f, 24f)
                lineToRelative(3.897f, -2.25f)
                verticalLineToRelative(-4.5f)
                lineTo(12f, 19.5f)
                lineToRelative(-6.495f, -3.75f)
                verticalLineToRelative(-7.5f)
                lineTo(12f, 4.5f)
                lineToRelative(6.495f, 3.75f)
                verticalLineToRelative(15f)
                lineTo(22.393f, 21f)
                verticalLineTo(6f)
                lineTo(12f, 0f)
                lineTo(1.607f, 6f)
                close()
            }
        }.build()
        return _Qdrant!!
    }

@Suppress("ObjectPropertyName")
private var _Qdrant: ImageVector? = null
