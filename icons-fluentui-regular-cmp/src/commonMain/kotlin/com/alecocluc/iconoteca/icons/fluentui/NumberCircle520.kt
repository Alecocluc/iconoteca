package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle520: ImageVector
    get() {
        if (_NumberCircle520 != null) {
            return _NumberCircle520!!
        }
        _NumberCircle520 = ImageVector.Builder(
            name = "NumberCircle520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-7f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(5.3f, -3.55f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8.8f, 6f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(9.25f)
                lineToRelative(-0.2f, 1.74f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.42f, 0f, 0.95f, 0f, 1.22f, 0.04f)
                arcToRelative(2.87f, 2.87f, 0f, true, true, -2.97f, 4.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.45f)
                arcToRelative(1.87f, 1.87f, 0f, true, false, 1.94f, -2.7f)
                arcToRelative(10.51f, 10.51f, 0f, false, false, -1.64f, -0.02f)
                horizontalLineToRelative(-0.17f)
                lineToRelative(-0.05f, 0.01f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.55f)
                lineToRelative(0.3f, -2.75f)
                close()
            }
        }.build()
        return _NumberCircle520!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle520: ImageVector? = null
