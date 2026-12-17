package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowFingerprint32: ImageVector
    get() {
        if (_WindowFingerprint32 != null) {
            return _WindowFingerprint32!!
        }
        _WindowFingerprint32 = ImageVector.Builder(
            name = "WindowFingerprint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1f, -2f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(22f)
                verticalLineToRelative(4.92f)
                arcToRelative(9.55f, 9.55f, 0f, false, true, 2f, 1.66f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(5f)
                verticalLineTo(7.5f)
                close()
                moveTo(22f, 18f)
                curveToRelative(-0.44f, 0f, -0.87f, 0.05f, -1.29f, 0.14f)
                arcToRelative(1f, 1f, 0f, true, true, -0.42f, -1.96f)
                arcToRelative(8.03f, 8.03f, 0f, false, true, 8.28f, 3.25f)
                arcToRelative(1f, 1f, 0f, true, true, -1.64f, 1.14f)
                arcTo(6f, 6f, 0f, false, false, 22f, 18f)
                close()
                moveToRelative(-4.3f, 0.39f)
                arcToRelative(1f, 1f, 0f, false, true, 0.01f, 1.41f)
                arcTo(5.98f, 5.98f, 0f, false, false, 16f, 24f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -2.18f, 0.87f, -4.16f, 2.29f, -5.6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.01f)
                close()
                moveToRelative(11.21f, 4.11f)
                arcToRelative(1f, 1f, 0f, false, true, 1.07f, 0.93f)
                lineTo(30f, 24f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.14f, 0f, -0.29f, -0.02f, -0.43f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, -1.07f)
                close()
                moveToRelative(-9.38f, 1.14f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.97f, 0.36f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -8.95f, -0.64f)
                arcToRelative(1f, 1f, 0f, false, false, 1.98f, 0.28f)
                close()
                moveTo(19.5f, 27f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3.5f, -3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _WindowFingerprint32!!
    }

@Suppress("ObjectPropertyName")
private var _WindowFingerprint32: ImageVector? = null
