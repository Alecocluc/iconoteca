package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ce: ImageVector
    get() {
        if (_Ce != null) {
            return _Ce!!
        }
        _Ce = ImageVector.Builder(
            name = "Ce",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 20.53f)
                verticalLineToRelative(-2.59f)
                arcToRelative(6f, 6f, 0f, false, true, -0.857f, 0.06f)
                arcToRelative(6f, 6f, 0f, false, true, -5.862f, -4.714f)
                horizontalLineToRelative(5.005f)
                verticalLineToRelative(-2.571f)
                horizontalLineTo(17.28f)
                arcTo(6f, 6f, 0f, false, true, 24f, 6.06f)
                verticalLineTo(3.47f)
                arcToRelative(9f, 9f, 0f, false, false, -0.857f, -0.042f)
                arcToRelative(8.571f, 8.571f, 0f, true, false, 0.857f, 17.1f)
                moveTo(0f, 12f)
                arcToRelative(8.57f, 8.57f, 0f, false, false, 9.486f, 8.524f)
                verticalLineTo(17.93f)
                quadToRelative(-0.448f, 0.07f, -0.915f, 0.07f)
                arcToRelative(6f, 6f, 0f, true, true, 0.915f, -11.93f)
                verticalLineTo(3.477f)
                arcToRelative(9f, 9f, 0f, false, false, -0.915f, -0.048f)
                arcTo(8.57f, 8.57f, 0f, false, false, 0f, 12f)
            }
        }.build()
        return _Ce!!
    }

@Suppress("ObjectPropertyName")
private var _Ce: ImageVector? = null
