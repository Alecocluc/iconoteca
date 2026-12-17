package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCommunityAdd20: ImageVector
    get() {
        if (_PeopleCommunityAdd20 != null) {
            return _PeopleCommunityAdd20!!
        }
        _PeopleCommunityAdd20 = ImageVector.Builder(
            name = "PeopleCommunityAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-4.95f, 8f)
                curveToRelative(-0.03f, 0.16f, -0.05f, 0.33f, -0.05f, 0.5f)
                verticalLineTo(14f)
                curveToRelative(0f, 1.53f, 0.69f, 2.9f, 1.77f, 3.81f)
                lineToRelative(-0.17f, 0.05f)
                arcToRelative(4f, 4f, 0f, false, true, -4.9f, -2.82f)
                lineToRelative(-0.65f, -2.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.06f, -1.84f)
                lineTo(5.05f, 10f)
                close()
                moveTo(16.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-13f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(4f, 5f)
                curveTo(6.67f, 9f, 6f, 9.67f, 6f, 10.5f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 4.25f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 2.92f, -8.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.67f, -0.17f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _PeopleCommunityAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCommunityAdd20: ImageVector? = null
