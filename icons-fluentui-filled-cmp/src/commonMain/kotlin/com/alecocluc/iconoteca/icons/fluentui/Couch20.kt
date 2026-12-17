package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Couch20: ImageVector
    get() {
        if (_Couch20 != null) {
            return _Couch20!!
        }
        _Couch20 = ImageVector.Builder(
            name = "Couch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                horizontalLineToRelative(6.34f)
                arcTo(3f, 3f, 0f, false, true, 16f, 7f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(2f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.94f, 1.5f)
                curveToRelative(-0.07f, 0.27f, -0.28f, 0.5f, -0.56f, 0.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.23f, -0.56f, -0.5f)
                arcTo(2f, 2f, 0f, false, false, 2f, 10f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _Couch20!!
    }

@Suppress("ObjectPropertyName")
private var _Couch20: ImageVector? = null
