package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mubi: ImageVector
    get() {
        if (_Mubi != null) {
            return _Mubi!!
        }
        _Mubi = ImageVector.Builder(
            name = "Mubi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.357f, 0.033f)
                arcTo(3.357f, 3.357f, 0f, false, false, 0f, 3.39f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.357f, 3.357f)
                arcTo(3.357f, 3.357f, 0f, false, false, 6.713f, 3.39f)
                arcTo(3.357f, 3.357f, 0f, false, false, 3.357f, 0.033f)
                close()
                moveToRelative(8.643f, 0f)
                arcTo(3.357f, 3.357f, 0f, false, false, 8.645f, 3.39f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 6.746f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.357f, -3.357f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 0.033f)
                close()
                moveToRelative(-8.643f, 8.61f)
                arcTo(3.357f, 3.357f, 0f, false, false, 0f, 12f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.357f, 3.355f)
                arcTo(3.357f, 3.357f, 0f, false, false, 6.713f, 12f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, -3.356f, -3.357f)
                close()
                moveToRelative(8.643f, 0f)
                arcTo(3.357f, 3.357f, 0f, false, false, 8.645f, 12f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 15.355f)
                arcTo(3.357f, 3.357f, 0f, false, false, 15.357f, 12f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 8.643f)
                close()
                moveToRelative(8.643f, 0f)
                arcTo(3.357f, 3.357f, 0f, false, false, 17.287f, 12f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.356f, 3.355f)
                arcTo(3.357f, 3.357f, 0f, false, false, 24f, 12f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, -3.357f, -3.357f)
                close()
                moveToRelative(-17.286f, 8.61f)
                arcTo(3.357f, 3.357f, 0f, false, false, 0f, 20.612f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.357f, 3.356f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.356f, -3.356f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, -3.356f, -3.357f)
                close()
                moveToRelative(8.643f, 0f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, -3.355f, 3.358f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 23.967f)
                arcToRelative(3.357f, 3.357f, 0f, false, false, 3.357f, -3.356f)
                arcTo(3.357f, 3.357f, 0f, false, false, 12f, 17.254f)
                close()
            }
        }.build()
        return _Mubi!!
    }

@Suppress("ObjectPropertyName")
private var _Mubi: ImageVector? = null
