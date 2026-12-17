package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DoNotTouch: ImageVector
    get() {
        if (_DoNotTouch != null) {
            return _DoNotTouch!!
        }
        _DoNotTouch = ImageVector.Builder(
            name = "DoNotTouch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 10.17f)
                lineToRelative(-2.5f, -2.5f)
                verticalLineTo(1f)
                horizontalLineTo(13f)
                verticalLineToRelative(9.17f)
                close()
                moveTo(20f, 4f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(2f)
                horizontalLineTo(14f)
                verticalLineToRelative(9.17f)
                lineToRelative(6f, 6f)
                verticalLineTo(4f)
                close()
                moveTo(9.5f, 3f)
                horizontalLineTo(7.01f)
                verticalLineToRelative(1.18f)
                lineTo(9.5f, 6.67f)
                verticalLineTo(3f)
                close()
                moveToRelative(11.69f, 18.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(7f, 9.83f)
                verticalLineToRelative(4.3f)
                lineToRelative(-3.32f, -1.9f)
                lineTo(2f, 13.88f)
                lineTo(9.68f, 22f)
                horizontalLineToRelative(9.54f)
                lineToRelative(0.56f, 0.61f)
                lineToRelative(1.41f, -1.42f)
                close()
            }
        }.build()
        return _DoNotTouch!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotTouch: ImageVector? = null
