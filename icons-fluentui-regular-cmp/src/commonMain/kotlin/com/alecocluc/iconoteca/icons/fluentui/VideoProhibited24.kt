package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoProhibited24: ImageVector
    get() {
        if (_VideoProhibited24 != null) {
            return _VideoProhibited24!!
        }
        _VideoProhibited24 = ImageVector.Builder(
            name = "VideoProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(-2.25f, 8.8f)
                arcToRelative(4f, 4f, 0f, false, false, 5.56f, -5.56f)
                lineToRelative(-5.56f, 5.57f)
                close()
                moveTo(12.75f, 5f)
                curveTo(14.55f, 5f, 16f, 6.46f, 16f, 8.25f)
                verticalLineToRelative(0.31f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                lineTo(16f, 15.44f)
                verticalLineToRelative(0.31f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(0.2f, -0.48f, 0.34f, -0.98f, 0.42f, -1.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.58f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(2.48f)
                curveToRelative(-0.55f, 0.3f, -1.06f, 0.65f, -1.5f, 1.08f)
                verticalLineTo(8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(6.5f, 12.5f)
                arcToRelative(4f, 4f, 0f, false, false, -3.3f, 6.25f)
                lineToRelative(5.55f, -5.56f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -2.25f, -0.69f)
                close()
                moveToRelative(14f, -4.75f)
                curveToRelative(0f, -0.2f, -0.22f, -0.32f, -0.4f, -0.2f)
                lineTo(16f, 10.38f)
                verticalLineToRelative(3.24f)
                lineToRelative(4.1f, 2.83f)
                curveToRelative(0.18f, 0.12f, 0.4f, 0f, 0.4f, -0.2f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _VideoProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoProhibited24: ImageVector? = null
