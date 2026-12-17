package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonP16: ImageVector
    get() {
        if (_ShareScreenPersonP16 != null) {
            return _ShareScreenPersonP16!!
        }
        _ShareScreenPersonP16 = ImageVector.Builder(
            name = "ShareScreenPersonP16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                arcToRelative(0.27f, 0.27f, 0f, false, true, -0.26f, -0.25f)
                curveToRelative(-0.04f, -0.52f, -0.22f, -1f, -0.49f, -1.4f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.55f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.01f, 1f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(11.5f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(2.5f, 0f, 3.5f, -1.25f, 3.5f, -2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.25f, 1f, 2.5f, 3.5f, 2.5f)
                close()
                moveToRelative(-8f, -10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineTo(3.5f)
                close()
                moveTo(5f, 8f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ShareScreenPersonP16!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonP16: ImageVector? = null
