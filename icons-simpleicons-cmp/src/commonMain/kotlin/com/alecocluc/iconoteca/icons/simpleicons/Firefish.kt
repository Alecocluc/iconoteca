package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Firefish: ImageVector
    get() {
        if (_Firefish != null) {
            return _Firefish!!
        }
        _Firefish = ImageVector.Builder(
            name = "Firefish",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.771f, 0f)
                curveToRelative(-0.68f, -0.016f, -1.342f, 0.507f, -1.342f, 1.304f)
                verticalLineTo(7.27f)
                curveToRelative(0f, 0.719f, 0.582f, 1.301f, 1.3f, 1.301f)
                horizontalLineToRelative(5.967f)
                curveToRelative(1.16f, 0f, 1.74f, -1.401f, 0.92f, -2.22f)
                lineTo(17.65f, 0.383f)
                arcToRelative(1.275f, 1.275f, 0f, false, false, -0.879f, -0.383f)
                close()
                moveTo(6.573f, 0.106f)
                curveToRelative(-0.672f, -0.017f, -1.326f, 0.5f, -1.326f, 1.287f)
                verticalLineToRelative(5.892f)
                curveToRelative(0f, 0.71f, 0.575f, 1.285f, 1.285f, 1.285f)
                horizontalLineToRelative(5.892f)
                curveToRelative(1.145f, 0f, 1.718f, -1.384f, 0.908f, -2.194f)
                lineTo(7.44f, 0.484f)
                arcToRelative(1.259f, 1.259f, 0f, false, false, -0.867f, -0.379f)
                close()
                moveTo(1.286f, 10.287f)
                curveToRelative(-0.71f, 0f, -1.286f, 0.576f, -1.286f, 1.286f)
                verticalLineToRelative(11.142f)
                curveTo(0f, 23.425f, 0.576f, 24f, 1.286f, 24f)
                horizontalLineToRelative(11.143f)
                curveToRelative(0.71f, 0f, 1.285f, -0.575f, 1.285f, -1.285f)
                verticalLineTo(11.573f)
                curveToRelative(0f, -0.71f, -0.575f, -1.286f, -1.285f, -1.286f)
                close()
                moveToRelative(15.485f, 0f)
                curveToRelative(-0.68f, -0.017f, -1.342f, 0.507f, -1.342f, 1.304f)
                verticalLineToRelative(5.966f)
                curveToRelative(0f, 0.718f, 0.582f, 1.3f, 1.3f, 1.3f)
                horizontalLineToRelative(5.967f)
                curveToRelative(1.16f, 0f, 1.74f, -1.4f, 0.92f, -2.22f)
                lineTo(17.65f, 10.67f)
                arcToRelative(1.275f, 1.275f, 0f, false, false, -0.879f, -0.384f)
                close()
                moveTo(3.43f, 17.144f)
                arcToRelative(1.714f, 1.714f, 0f, true, true, 0f, 3.428f)
                arcToRelative(1.714f, 1.714f, 0f, false, true, 0f, -3.428f)
                close()
                moveToRelative(4.285f, 0f)
                arcToRelative(1.714f, 1.714f, 0f, true, true, 0f, 3.428f)
                arcToRelative(1.714f, 1.714f, 0f, false, true, 0f, -3.428f)
                close()
            }
        }.build()
        return _Firefish!!
    }

@Suppress("ObjectPropertyName")
private var _Firefish: ImageVector? = null
