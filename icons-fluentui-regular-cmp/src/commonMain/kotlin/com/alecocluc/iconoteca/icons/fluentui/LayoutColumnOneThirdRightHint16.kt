package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutColumnOneThirdRightHint16: ImageVector
    get() {
        if (_LayoutColumnOneThirdRightHint16 != null) {
            return _LayoutColumnOneThirdRightHint16!!
        }
        _LayoutColumnOneThirdRightHint16 = ImageVector.Builder(
            name = "LayoutColumnOneThirdRightHint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(7f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveTo(3f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7f)
                close()
                moveToRelative(0f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                close()
                moveTo(7f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(3f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(0.5f, 11f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _LayoutColumnOneThirdRightHint16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnOneThirdRightHint16: ImageVector? = null
