package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSignature32: ImageVector
    get() {
        if (_DocumentSignature32 != null) {
            return _DocumentSignature32!!
        }
        _DocumentSignature32 = ImageVector.Builder(
            name = "DocumentSignature32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10.17f)
                arcToRelative(3f, 3f, 0f, false, true, 2.12f, 0.88f)
                lineToRelative(5.83f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0.57f, 0.79f)
                arcToRelative(4.38f, 4.38f, 0f, false, false, -2.1f, 0.5f)
                lineTo(19f, 4.4f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4.58f)
                curveToRelative(-0.38f, 0.2f, -0.74f, 0.47f, -1.07f, 0.8f)
                lineToRelative(-1.2f, 1.2f)
                horizontalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-5.34f)
                lineToRelative(2f, -1.98f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(5f)
                close()
                moveToRelative(15.04f, 19.47f)
                lineToRelative(8.61f, -8.55f)
                arcToRelative(2.88f, 2.88f, 0f, true, false, -4.07f, -4.07f)
                lineTo(16f, 20.49f)
                curveToRelative(-0.34f, 0.33f, -0.57f, 0.75f, -0.7f, 1.2f)
                lineTo(14.73f, 24f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.33f, -0.05f)
                lineToRelative(2.94f, -0.76f)
                arcToRelative(2.8f, 2.8f, 0f, false, false, 1.27f, -0.72f)
                close()
            }
        }.build()
        return _DocumentSignature32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSignature32: ImageVector? = null
