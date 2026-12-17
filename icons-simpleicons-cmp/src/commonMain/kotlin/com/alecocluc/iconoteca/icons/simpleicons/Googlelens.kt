package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlelens: ImageVector
    get() {
        if (_Googlelens != null) {
            return _Googlelens!!
        }
        _Googlelens = ImageVector.Builder(
            name = "Googlelens",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 17.333f)
                quadToRelative(-1.667f, 0f, -2.833f, -1.166f)
                quadTo(8f, 15f, 8f, 13.333f)
                quadToRelative(0f, -1.666f, 1.167f, -2.833f)
                quadTo(10.333f, 9.333f, 12f, 9.333f)
                quadToRelative(1.667f, 0f, 2.833f, 1.167f)
                quadTo(16f, 11.667f, 16f, 13.333f)
                quadToRelative(0f, 1.667f, -1.167f, 2.834f)
                quadToRelative(-1.166f, 1.166f, -2.833f, 1.166f)
                close()
                moveToRelative(8f, 5.334f)
                quadToRelative(-1.1f, 0f, -1.883f, -0.784f)
                quadToRelative(-0.784f, -0.783f, -0.784f, -1.883f)
                reflectiveQuadToRelative(0.784f, -1.883f)
                quadToRelative(0.783f, -0.784f, 1.883f, -0.784f)
                reflectiveQuadToRelative(1.883f, 0.784f)
                quadToRelative(0.784f, 0.783f, 0.784f, 1.883f)
                reflectiveQuadToRelative(-0.784f, 1.883f)
                quadToRelative(-0.783f, 0.784f, -1.883f, 0.784f)
                close()
                moveTo(5.333f, 24f)
                quadToRelative(-2.2f, 0f, -3.766f, -1.567f)
                quadTo(0f, 20.867f, 0f, 18.667f)
                verticalLineTo(16f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(2.667f)
                quadToRelative(0f, 1.1f, 0.783f, 1.883f)
                quadToRelative(0.783f, 0.783f, 1.883f, 0.783f)
                horizontalLineTo(12f)
                verticalLineTo(24f)
                close()
                moveToRelative(16f, -10.667f)
                verticalLineTo(8f)
                quadToRelative(0f, -1.1f, -0.783f, -1.883f)
                quadToRelative(-0.783f, -0.784f, -1.883f, -0.784f)
                horizontalLineTo(5.333f)
                quadToRelative(-1.1f, 0f, -1.883f, 0.784f)
                quadTo(2.667f, 6.9f, 2.667f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(0f)
                verticalLineTo(8f)
                quadToRelative(0f, -2.2f, 1.567f, -3.767f)
                quadToRelative(1.566f, -1.566f, 3.766f, -1.566f)
                horizontalLineTo(8f)
                lineTo(9.333f, 0f)
                horizontalLineToRelative(5.334f)
                lineTo(16f, 2.667f)
                horizontalLineToRelative(2.667f)
                quadToRelative(2.2f, 0f, 3.766f, 1.566f)
                quadTo(24f, 5.8f, 24f, 8f)
                verticalLineToRelative(5.333f)
                close()
            }
        }.build()
        return _Googlelens!!
    }

@Suppress("ObjectPropertyName")
private var _Googlelens: ImageVector? = null
