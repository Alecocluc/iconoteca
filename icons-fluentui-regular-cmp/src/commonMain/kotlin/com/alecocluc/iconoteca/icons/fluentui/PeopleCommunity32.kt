package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleCommunity32: ImageVector
    get() {
        if (_PeopleCommunity32 != null) {
            return _PeopleCommunity32!!
        }
        _PeopleCommunity32 = ImageVector.Builder(
            name = "PeopleCommunity32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-4.5f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveTo(6f, 8f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(22f, 0f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(8.5f, 16.5f)
                curveToRelative(0f, -0.22f, 0.02f, -0.44f, 0.05f, -0.65f)
                lineToRelative(-4.7f, 1.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.76f, 3.06f)
                lineToRelative(0.9f, 3.38f)
                arcToRelative(6f, 6f, 0f, false, false, 8f, 4.03f)
                curveToRelative(-0.54f, -0.48f, -1f, -1.05f, -1.39f, -1.67f)
                arcToRelative(4f, 4f, 0f, false, true, -4.68f, -2.88f)
                lineToRelative(-0.9f, -3.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, -0.61f)
                lineToRelative(4.13f, -1.1f)
                verticalLineTo(16.5f)
                close()
                moveToRelative(13.16f, 11.3f)
                arcToRelative(6.07f, 6.07f, 0f, false, true, -0.65f, -0.22f)
                curveToRelative(0.54f, -0.48f, 1f, -1.04f, 1.39f, -1.67f)
                arcToRelative(4f, 4f, 0f, false, false, 4.67f, -2.88f)
                lineToRelative(0.9f, -3.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.34f, -0.61f)
                lineToRelative(-4.13f, -1.1f)
                verticalLineTo(16.5f)
                curveToRelative(0f, -0.22f, -0.02f, -0.44f, -0.05f, -0.65f)
                lineToRelative(4.7f, 1.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.76f, 3.06f)
                lineToRelative(-0.9f, 3.38f)
                arcToRelative(6f, 6f, 0f, false, true, -7.35f, 4.24f)
                close()
                moveTo(12.5f, 14f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(22f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(22f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineToRelative(-5.5f)
                close()
            }
        }.build()
        return _PeopleCommunity32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunity32: ImageVector? = null
