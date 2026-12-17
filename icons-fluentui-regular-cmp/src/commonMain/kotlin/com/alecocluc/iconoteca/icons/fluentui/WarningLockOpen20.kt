package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WarningLockOpen20: ImageVector
    get() {
        if (_WarningLockOpen20 != null) {
            return _WarningLockOpen20!!
        }
        _WarningLockOpen20 = ImageVector.Builder(
            name = "WarningLockOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
                moveTo(7.37f, 3.56f)
                arcToRelative(3f, 3f, 0f, false, true, 5.26f, 0f)
                lineToRelative(3.4f, 6.18f)
                curveToRelative(-0.28f, 0.24f, -0.5f, 0.53f, -0.68f, 0.85f)
                lineToRelative(-3.6f, -6.55f)
                arcToRelative(2f, 2f, 0f, false, false, -3.5f, 0f)
                lineToRelative(-5.5f, 10f)
                arcTo(2f, 2f, 0f, false, false, 4.5f, 17f)
                horizontalLineTo(11f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcToRelative(3f, 3f, 0f, false, true, -2.63f, -4.44f)
                lineToRelative(5.5f, -10f)
                close()
                moveToRelative(8.13f, 11.69f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-5.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -6.25f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _WarningLockOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _WarningLockOpen20: ImageVector? = null
