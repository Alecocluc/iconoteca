package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Crunchbase: ImageVector
    get() {
        if (_Crunchbase != null) {
            return _Crunchbase!!
        }
        _Crunchbase = ImageVector.Builder(
            name = "Crunchbase",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.6f, 0f)
                horizontalLineTo(2.4f)
                arcTo(2.41f, 2.41f, 0f, false, false, 0f, 2.4f)
                verticalLineToRelative(19.2f)
                arcTo(2.41f, 2.41f, 0f, false, false, 2.4f, 24f)
                horizontalLineToRelative(19.2f)
                arcToRelative(2.41f, 2.41f, 0f, false, false, 2.4f, -2.4f)
                verticalLineTo(2.4f)
                arcTo(2.41f, 2.41f, 0f, false, false, 21.6f, 0f)
                close()
                moveTo(7.045f, 14.465f)
                arcTo(2.11f, 2.11f, 0f, false, false, 9.84f, 13.42f)
                horizontalLineToRelative(1.66f)
                arcToRelative(3.69f, 3.69f, 0f, true, true, 0f, -1.75f)
                horizontalLineTo(9.84f)
                arcToRelative(2.11f, 2.11f, 0f, true, false, -2.795f, 2.795f)
                close()
                moveToRelative(11.345f, 0.845f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, -1.06f, 0.63f)
                arcToRelative(3.68f, 3.68f, 0f, false, true, -3.39f, -0.38f)
                verticalLineToRelative(0.38f)
                horizontalLineToRelative(-1.51f)
                verticalLineTo(5.37f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(4.11f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 1.8f, -0.63f)
                horizontalLineTo(16f)
                arcToRelative(3.67f, 3.67f, 0f, false, true, 2.39f, 6.46f)
                close()
                moveToRelative(-0.223f, -2.766f)
                arcToRelative(2.104f, 2.104f, 0f, true, true, -4.207f, 0f)
                arcToRelative(2.104f, 2.104f, 0f, false, true, 4.207f, 0f)
                close()
            }
        }.build()
        return _Crunchbase!!
    }

@Suppress("ObjectPropertyName")
private var _Crunchbase: ImageVector? = null
