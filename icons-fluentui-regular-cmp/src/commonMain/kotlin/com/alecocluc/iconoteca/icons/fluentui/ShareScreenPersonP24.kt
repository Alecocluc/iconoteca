package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonP24: ImageVector
    get() {
        if (_ShareScreenPersonP24 != null) {
            return _ShareScreenPersonP24!!
        }
        _ShareScreenPersonP24 = ImageVector.Builder(
            name = "ShareScreenPersonP24",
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
                moveTo(7.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(13.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, -5.5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(2f, 4f)
                horizontalLineTo(8.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                close()
            }
        }.build()
        return _ShareScreenPersonP24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonP24: ImageVector? = null
