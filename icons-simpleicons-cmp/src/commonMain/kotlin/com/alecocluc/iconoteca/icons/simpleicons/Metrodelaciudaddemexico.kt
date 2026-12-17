package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Metrodelaciudaddemexico: ImageVector
    get() {
        if (_Metrodelaciudaddemexico != null) {
            return _Metrodelaciudaddemexico!!
        }
        _Metrodelaciudaddemexico = ImageVector.Builder(
            name = "Metrodelaciudaddemexico",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.965f, 8.704f)
                verticalLineTo(24f)
                horizontalLineTo(0.008f)
                verticalLineTo(6.864f)
                horizontalLineToRelative(2.097f)
                curveToRelative(1.066f, 0f, 1.86f, 0.774f, 1.86f, 1.84f)
                moveToRelative(2.366f, -1.84f)
                curveToRelative(0.268f, 0.521f, 0.521f, 1.315f, 0.521f, 1.84f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.685f)
                verticalLineTo(8.704f)
                arcToRelative(1.784f, 1.784f, 0f, false, false, -1.84f, -1.84f)
                moveTo(17.4f, 24f)
                verticalLineTo(8.704f)
                arcToRelative(1.795f, 1.795f, 0f, false, false, -1.844f, -1.84f)
                horizontalLineToRelative(-2.382f)
                curveToRelative(0.269f, 0.521f, 0.269f, 1.315f, 0.269f, 1.84f)
                verticalLineTo(24f)
                moveTo(0.008f, 3.953f)
                verticalLineTo(0f)
                horizontalLineToRelative(15.549f)
                curveToRelative(4.75f, 0f, 8.435f, 3.953f, 8.435f, 8.704f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.685f)
                verticalLineTo(8.704f)
                arcToRelative(4.735f, 4.735f, 0f, false, false, -4.75f, -4.75f)
                close()
            }
        }.build()
        return _Metrodelaciudaddemexico!!
    }

@Suppress("ObjectPropertyName")
private var _Metrodelaciudaddemexico: ImageVector? = null
