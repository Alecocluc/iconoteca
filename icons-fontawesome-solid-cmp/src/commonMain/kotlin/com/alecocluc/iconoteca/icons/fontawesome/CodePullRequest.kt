package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CodePullRequest: ImageVector
    get() {
        if (_CodePullRequest != null) {
            return _CodePullRequest!!
        }
        _CodePullRequest = ImageVector.Builder(
            name = "CodePullRequest",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(328f, 24f)
                curveToRelative(0f, -9.7f, -5.8f, -18.5f, -14.8f, -22.2f)
                reflectiveCurveTo(293.9f, 0.2f, 287f, 7f)
                lineTo(231f, 63f)
                curveToRelative(-9.4f, 9.4f, -9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(56f, 56f)
                curveToRelative(6.9f, 6.9f, 17.2f, 8.9f, 26.2f, 5.2f)
                reflectiveCurveTo(328f, 145.7f, 328f, 136f)
                lineToRelative(0f, -24f)
                lineToRelative(24f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 214.7f)
                curveToRelative(-28.3f, 12.3f, -48f, 40.5f, -48f, 73.3f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -32.8f, -19.7f, -61f, -48f, -73.3f)
                lineTo(448f, 144f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineToRelative(-24f, 0f)
                lineToRelative(0f, -24f)
                close()
                moveTo(72f, 80f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(56f, 73.3f)
                curveToRelative(28.3f, -12.3f, 48f, -40.5f, 48f, -73.3f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                reflectiveCurveTo(16f, 35.8f, 16f, 80f)
                curveToRelative(0f, 32.8f, 19.7f, 61f, 48f, 73.3f)
                lineToRelative(0f, 205.3f)
                curveToRelative(-28.3f, 12.3f, -48f, 40.5f, -48f, 73.3f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -32.8f, -19.7f, -61f, -48f, -73.3f)
                lineToRelative(0f, -205.3f)
                close()
                moveTo(72f, 432f)
                arcToRelative(24f, 24f, 0f, true, true, 48f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, -48f, 0f)
                close()
                moveToRelative(344f, -24f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
            }
        }.build()
        return _CodePullRequest!!
    }

@Suppress("ObjectPropertyName")
private var _CodePullRequest: ImageVector? = null
