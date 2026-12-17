package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardTextRtl24: ImageVector
    get() {
        if (_ClipboardTextRtl24 != null) {
            return _ClipboardTextRtl24!!
        }
        _ClipboardTextRtl24 = ImageVector.Builder(
            name = "ClipboardTextRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.98f, 3.94f)
                arcTo(2.25f, 2.25f, 0f, false, false, 13.75f, 2f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-1.14f, 0f, -2.08f, 0.85f, -2.23f, 1.94f)
                lineToRelative(-0.01f, 0.14f)
                verticalLineTo(4f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 4f, 4f, 5f, 4f, 6.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 20.99f, 5f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(20f, 5.01f, 19f, 4f, 17.75f, 4f)
                horizontalLineToRelative(-1.76f)
                verticalLineToRelative(0.08f)
                lineToRelative(-0.01f, -0.14f)
                close()
                moveToRelative(-5.73f, -0.44f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(8f, 9f)
                horizontalLineToRelative(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 9f)
                close()
                moveToRelative(3.25f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(10f, 17f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
            }
        }.build()
        return _ClipboardTextRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTextRtl24: ImageVector? = null
