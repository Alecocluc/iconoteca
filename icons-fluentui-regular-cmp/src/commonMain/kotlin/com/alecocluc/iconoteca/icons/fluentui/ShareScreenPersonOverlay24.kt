package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonOverlay24: ImageVector
    get() {
        if (_ShareScreenPersonOverlay24 != null) {
            return _ShareScreenPersonOverlay24!!
        }
        _ShareScreenPersonOverlay24 = ImageVector.Builder(
            name = "ShareScreenPersonOverlay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(7.25f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -1.5f, -2.87f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.06f)
                curveToRelative(-0.2f, 0.38f, -0.31f, 0.81f, -0.31f, 1.27f)
                verticalLineToRelative(0.1f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 0.13f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(18.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(3.21f, 0f, 4.5f, -1.57f, 4.5f, -3.13f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, -0.8f, -1.77f, -1.77f, -1.77f)
                horizontalLineToRelative(-5.46f)
                curveToRelative(-0.98f, 0f, -1.77f, 0.8f, -1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 1.57f, 1.29f, 3.13f, 4.5f, 3.13f)
                close()
                moveTo(6f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _ShareScreenPersonOverlay24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonOverlay24: ImageVector? = null
