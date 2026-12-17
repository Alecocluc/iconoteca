package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookGlobe20: ImageVector
    get() {
        if (_BookGlobe20 != null) {
            return _BookGlobe20!!
        }
        _BookGlobe20 = ImageVector.Builder(
            name = "BookGlobe20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 10.5f)
                lineToRelative(-0.04f, -0.02f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -0.15f, -0.14f)
                arcToRelative(2.76f, 2.76f, 0f, false, true, -0.4f, -0.82f)
                arcTo(9.4f, 9.4f, 0f, false, true, 9.01f, 9f)
                horizontalLineToRelative(1.98f)
                arcToRelative(9.4f, 9.4f, 0f, false, true, -0.4f, 2.52f)
                curveToRelative(-0.13f, 0.38f, -0.27f, 0.65f, -0.4f, 0.82f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -0.15f, 0.14f)
                arcToRelative(0.15f, 0.15f, 0f, false, true, -0.03f, 0.02f)
                horizontalLineTo(10f)
                close()
                moveTo(13.97f, 9f)
                arcToRelative(4f, 4f, 0f, false, true, -2.6f, 3.26f)
                lineToRelative(0.17f, -0.42f)
                curveToRelative(0.25f, -0.76f, 0.41f, -1.75f, 0.45f, -2.84f)
                horizontalLineToRelative(1.98f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(-1.98f)
                arcToRelative(10.43f, 10.43f, 0f, false, false, -0.61f, -3.26f)
                arcTo(4f, 4f, 0f, false, true, 13.97f, 8f)
                close()
                moveToRelative(-5.35f, 4.26f)
                arcTo(4f, 4f, 0f, false, true, 6.03f, 9f)
                horizontalLineToRelative(1.98f)
                arcToRelative(10.43f, 10.43f, 0f, false, false, 0.61f, 3.26f)
                close()
                moveTo(6.03f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.6f, -3.26f)
                lineToRelative(-0.17f, 0.42f)
                curveToRelative(-0.25f, 0.76f, -0.41f, 1.75f, -0.45f, 2.84f)
                horizontalLineTo(6.03f)
                close()
                moveTo(10f, 4.5f)
                lineToRelative(0.04f, 0.02f)
                curveToRelative(0.04f, 0.02f, 0.09f, 0.06f, 0.15f, 0.14f)
                curveToRelative(0.13f, 0.17f, 0.27f, 0.44f, 0.4f, 0.82f)
                curveToRelative(0.21f, 0.64f, 0.36f, 1.52f, 0.4f, 2.52f)
                horizontalLineTo(9.01f)
                curveToRelative(0.04f, -1f, 0.19f, -1.88f, 0.4f, -2.52f)
                curveToRelative(0.13f, -0.38f, 0.27f, -0.65f, 0.4f, -0.82f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, 0.15f, -0.14f)
                arcToRelative(0.15f, 0.15f, 0f, false, true, 0.03f, -0.02f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _BookGlobe20!!
    }

@Suppress("ObjectPropertyName")
private var _BookGlobe20: ImageVector? = null
