package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Googlehome: ImageVector
    get() {
        if (_Googlehome != null) {
            return _Googlehome!!
        }
        _Googlehome = ImageVector.Builder(
            name = "Googlehome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcToRelative(1.44f, 1.44f, 0f, false, false, -0.947f, 0.399f)
                lineTo(0.547f, 10.762f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -0.342f, 0.808f)
                verticalLineToRelative(11.138f)
                curveToRelative(0f, 0.768f, 0.53f, 1.292f, 1.311f, 1.292f)
                horizontalLineToRelative(20.968f)
                curveToRelative(0.78f, 0f, 1.311f, -0.522f, 1.311f, -1.292f)
                verticalLineTo(11.57f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.34f, -0.804f)
                lineTo(15.68f, 3.097f)
                horizontalLineToRelative(-0.001f)
                lineTo(12.947f, 0.4f)
                arcTo(1.454f, 1.454f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(0f, 6.727f)
                lineToRelative(6.552f, 6.456f)
                verticalLineToRelative(5.65f)
                horizontalLineTo(5.446f)
                verticalLineToRelative(-5.65f)
                close()
            }
        }.build()
        return _Googlehome!!
    }

@Suppress("ObjectPropertyName")
private var _Googlehome: ImageVector? = null
