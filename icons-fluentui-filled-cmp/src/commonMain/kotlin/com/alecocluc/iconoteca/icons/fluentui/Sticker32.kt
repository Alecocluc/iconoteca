package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Sticker32: ImageVector
    get() {
        if (_Sticker32 != null) {
            return _Sticker32!!
        }
        _Sticker32 = ImageVector.Builder(
            name = "Sticker32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-7f)
                arcToRelative(5f, 5f, 0f, false, false, -4.94f, 4.21f)
                horizontalLineToRelative(-0.48f)
                arcTo(9.06f, 9.06f, 0f, false, true, 12.14f, 20f)
                arcToRelative(6.05f, 6.05f, 0f, false, true, -1.29f, -1.04f)
                lineToRelative(-0.05f, -0.06f)
                arcToRelative(1f, 1f, 0f, false, false, -1.6f, 1.2f)
                arcToRelative(9.94f, 9.94f, 0f, false, false, 0.5f, 0.55f)
                curveToRelative(0.31f, 0.3f, 0.78f, 0.68f, 1.4f, 1.06f)
                curveToRelative(1.2f, 0.72f, 2.97f, 1.41f, 5.4f, 1.5f)
                horizontalLineToRelative(0.5f)
                verticalLineTo(29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveTo(11f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(7.55f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.87f, 1.23f)
                lineToRelative(-7.45f, 7.45f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.23f, 0.87f)
                verticalLineTo(22f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6.55f)
                close()
            }
        }.build()
        return _Sticker32!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker32: ImageVector? = null
