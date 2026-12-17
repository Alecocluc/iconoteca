package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SelectObjectSkewDismiss24: ImageVector
    get() {
        if (_SelectObjectSkewDismiss24 != null) {
            return _SelectObjectSkewDismiss24!!
        }
        _SelectObjectSkewDismiss24 = ImageVector.Builder(
            name = "SelectObjectSkewDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.88f, 6.66f)
                arcToRelative(2f, 2f, 0f, false, false, 1.33f, 0.33f)
                arcToRelative(2f, 2f, 0f, true, false, -1.33f, -0.33f)
                close()
                moveTo(2f, 19f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -4f, 0f)
                close()
                moveTo(6.88f, 6.66f)
                arcToRelative(2f, 2f, 0f, false, false, 3f, -0.97f)
                arcToRelative(2f, 2f, 0f, true, false, -3f, 0.97f)
                close()
                moveTo(4.08f, 16f)
                lineToRelative(2.4f, -8.41f)
                curveToRelative(0.43f, 0.25f, 0.92f, 0.4f, 1.44f, 0.4f)
                lineToRelative(-2.4f, 8.42f)
                curveToRelative(-0.43f, -0.25f, -0.92f, -0.4f, -1.44f, -0.4f)
                close()
                moveTo(17.09f, 5.75f)
                horizontalLineToRelative(-6.18f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(6.18f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-5.69f, 14f)
                curveToRelative(-0.18f, -0.48f, -0.3f, -0.98f, -0.36f, -1.5f)
                horizontalLineTo(6.91f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(4.49f)
                close()
                moveTo(19.92f, 8f)
                lineToRelative(-0.9f, 3.18f)
                arcTo(6.52f, 6.52f, 0f, false, false, 17.5f, 11f)
                lineToRelative(0.97f, -3.41f)
                curveToRelative(0.43f, 0.25f, 0.92f, 0.4f, 1.44f, 0.4f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _SelectObjectSkewDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _SelectObjectSkewDismiss24: ImageVector? = null
