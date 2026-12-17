package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Script16: ImageVector
    get() {
        if (_Script16 != null) {
            return _Script16!!
        }
        _Script16 = ImageVector.Builder(
            name = "Script16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 1f)
                arcToRelative(2.1f, 2.1f, 0f, false, true, 0.5f, 0.07f)
                curveToRelative(-0.8f, 0.21f, -1.4f, 0.89f, -1.48f, 1.73f)
                lineToRelative(-0.02f, 0.14f)
                verticalLineTo(13.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 1f)
                horizontalLineTo(13f)
                close()
                moveTo(8f, 12f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.56f, 0.2f, 1.08f, 0.51f, 1.5f)
                horizontalLineTo(5.18f)
                horizontalLineToRelative(0.37f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(6f, -10f)
                arcToRelative(0.97f, 0.97f, 0f, false, false, -0.5f, 0.14f)
                curveToRelative(-0.3f, 0.17f, -0.5f, 0.49f, -0.5f, 0.86f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _Script16!!
    }

@Suppress("ObjectPropertyName")
private var _Script16: ImageVector? = null
