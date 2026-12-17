package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenStart16: ImageVector
    get() {
        if (_ShareScreenStart16 != null) {
            return _ShareScreenStart16!!
        }
        _ShareScreenStart16 = ImageVector.Builder(
            name = "ShareScreenStart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 3f)
                curveTo(1.78f, 3f, 1f, 3.78f, 1f, 4.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveTo(15f, 3.78f, 14.22f, 3f, 13.25f, 3f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(5.6f, 2.15f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.5f, 6.71f)
                verticalLineToRelative(3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.7f)
                lineTo(6.35f, 7.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ShareScreenStart16!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart16: ImageVector? = null
