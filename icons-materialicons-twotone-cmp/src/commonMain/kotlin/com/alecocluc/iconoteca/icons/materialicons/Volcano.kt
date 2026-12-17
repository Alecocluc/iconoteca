package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.49f, 10f)
                horizontalLineToRelative(-4.14f)
                lineToRelative(-1.49f, 3.74f)
                lineToRelative(-0.51f, 1.26f)
                horizontalLineTo(7.3f)
                lineToRelative(-2.22f, 5f)
                horizontalLineToRelative(14.27f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                horizontalLineToRelative(-7f)
                lineToRelative(-2f, 5f)
                horizontalLineTo(6f)
                lineToRelative(-4f, 9f)
                horizontalLineToRelative(20f)
                lineTo(18f, 8f)
                close()
                moveTo(7.3f, 15f)
                horizontalLineToRelative(3.05f)
                lineToRelative(0.5f, -1.26f)
                lineToRelative(1.5f, -3.74f)
                horizontalLineToRelative(4.14f)
                lineToRelative(2.86f, 10f)
                horizontalLineTo(5.08f)
                lineToRelative(2.22f, -5f)
                close()
                moveTo(13f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.121f, 4.468f)
                lineTo(18.95f, 2.64f)
                lineToRelative(1.414f, 1.414f)
                lineToRelative(-2.829f, 2.828f)
                close()
                moveTo(7.64f, 4.05f)
                lineToRelative(1.414f, -1.414f)
                lineToRelative(2.828f, 2.829f)
                lineToRelative(-1.414f, 1.414f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
