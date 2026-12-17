package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenStart24: ImageVector
    get() {
        if (_ShareScreenStart24 != null) {
            return _ShareScreenStart24!!
        }
        _ShareScreenStart24 = ImageVector.Builder(
            name = "ShareScreenStart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.25f)
                curveTo(2f, 5.01f, 3f, 4f, 4.25f, 4f)
                horizontalLineToRelative(15.5f)
                curveTo(20.99f, 4f, 22f, 5f, 22f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.25f)
                close()
                moveTo(12f, 7.25f)
                curveToRelative(0.2f, 0f, 0.39f, 0.07f, 0.53f, 0.22f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.97f, -1.97f)
                verticalLineToRelative(6.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.81f)
                lineToRelative(-1.97f, 1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, -0.22f)
                close()
            }
        }.build()
        return _ShareScreenStart24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart24: ImageVector? = null
